package com.sejong.partner.config;

import com.sejong.partner.partner.entity.Benefit;
import com.sejong.partner.partner.entity.Partner;
import com.sejong.partner.partner.entity.PartnerType;
import com.sejong.partner.partner.entity.Partnership;
import com.sejong.partner.partner.repository.BenefitRepository;
import com.sejong.partner.partner.repository.PartnerRepository;
import com.sejong.partner.partner.repository.PartnershipRepository;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Component
public class DummyDataLoader implements CommandLineRunner {
    private static final LocalDate DEFAULT_START = LocalDate.of(2026,9,1);
    private static final LocalDate DEFAULT_END = LocalDate.of(2027,2,28);

    // 제휴처 저장, 개수 확인
    private final PartnerRepository partnerRepository;
    // 계약 저장
    private final PartnershipRepository partnershipRepository;
    // 혜택 저장
    private final BenefitRepository benefitRepository;

    public DummyDataLoader(PartnerRepository partnerRepository,
                           PartnershipRepository partnershipRepository,
                           BenefitRepository benefitRepository){
        this.partnerRepository = partnerRepository;
        this.partnershipRepository = partnershipRepository;
        this.benefitRepository = benefitRepository;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void run(String... args) throws Exception {
        if (partnerRepository.count() > 0) {
            return;
        }

        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader()               // 첫 줄을 열 이름으로 사용
                .setSkipHeaderRecord(true) // 첫 줄은 데이터에서 제외
                .get();
        Map<String, Partner> partners = new HashMap<>();
        Map<String, Partnership> partnerships = new HashMap<>();

        try (BufferedReader reader = Files.newBufferedReader(Path.of("../data/partners.csv"))){
            reader.skip(1);
            for(CSVRecord row : format.parse(reader)){
                String name = row.get("name");
                Partner partner = partners.computeIfAbsent(name,
                        k->partnerRepository.save(new Partner(name, row.get("category"),
                        emptyToNull(row.get("region")), emptyToNull(row.get("address")),
                        emptyToNull(row.get("websiteUrl")), PartnerType.valueOf(row.get("type")),
                        null, null)));

                LocalDate endDate = row.get("endDate").isEmpty() ?
                        DEFAULT_END :
                        LocalDate.parse(row.get("endDate"));

                LocalDate startDate = row.get("startDate").isEmpty() ?
                        endDate.isBefore(DEFAULT_START) ?
                                LocalDate.parse(row.get("postDate")) :
                                DEFAULT_START :
                        LocalDate.parse(row.get("startDate"));

                Partnership partnership = partnerships.computeIfAbsent(name + row.get("sourceUrl"),
                        k -> partnershipRepository.save(new Partnership(partner, startDate, endDate,
                                LocalDate.parse(row.get("verifiedAt")), row.get("shortLabel"),
                                row.get("sourceUrl"))));

                benefitRepository.save(new Benefit(partnership, row.get("description"),
                        emptyToNull(row.get("usageCondition"))));
            }
        }
    }
    // CSV의 빈 칸("")을 DB에는 null로 저장
    private static String emptyToNull(String value) {
        return value.isEmpty() ? null : value;
    }
}
