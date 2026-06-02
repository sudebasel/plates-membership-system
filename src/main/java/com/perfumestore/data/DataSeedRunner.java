package com.perfumestore.data;

import com.perfumestore.entity.*;
import com.perfumestore.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeedRunner implements CommandLineRunner {

    private final TrainerRepository trainerRepository;
    private final MembershipPackageRepository membershipPackageRepository;
    private final PilatesServiceRepository pilatesServiceRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeedRunner(TrainerRepository trainerRepository, MembershipPackageRepository membershipPackageRepository, PilatesServiceRepository pilatesServiceRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.trainerRepository = trainerRepository;
        this.membershipPackageRepository = membershipPackageRepository;
        this.pilatesServiceRepository = pilatesServiceRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        seedTrainers();
        seedMembershipPackages();
        seedServices();
        seedAdminUser();
    }

    private void seedTrainers() {
        if (trainerRepository.count() > 0) return;

        List<Trainer> maleTrainers = List.of(
                Trainer.builder().firstName("Ahmet").lastName("Yilmaz").email("ahmet.yilmaz@plates.com").specialization("Reformer Pilates").experienceYears(8).gender(User.Gender.MALE).notes("Ileri seviye reformer pilates uzmani").hourlyRate(350.0).build(),
                Trainer.builder().firstName("Mehmet").lastName("Kaya").email("mehmet.kaya@plates.com").specialization("Functional Training").experienceYears(6).gender(User.Gender.MALE).notes("Guclendirme ve kondisyon uzmani").hourlyRate(300.0).build(),
                Trainer.builder().firstName("Burak").lastName("Demir").email("burak.demir@plates.com").specialization("Yoga").experienceYears(10).gender(User.Gender.MALE).notes("Sertifikali yoga egitmeni").hourlyRate(400.0).build(),
                Trainer.builder().firstName("Can").lastName("Ozturk").email("can.ozturk@plates.com").specialization("Stretching").experienceYears(5).gender(User.Gender.MALE).notes("Esneklik ve mobilite uzmani").hourlyRate(250.0).build(),
                Trainer.builder().firstName("Emre").lastName("Sahin").email("emre.sahin@plates.com").specialization("Grup Dersleri").experienceYears(7).gender(User.Gender.MALE).notes("Grup fitness lideri ve motivasyon uzmani").hourlyRate(320.0).build()
        );

        List<Trainer> femaleTrainers = List.of(
                Trainer.builder().firstName("Ayse").lastName("Kara").email("ayse.kara@plates.com").specialization("Reformer Pilates").experienceYears(9).gender(User.Gender.FEMALE).notes("Hamilelik oncesi ve sonrasi pilates uzmani").hourlyRate(380.0).build(),
                Trainer.builder().firstName("Fatma").lastName("Aydin").email("fatma.aydin@plates.com").specialization("Yoga").experienceYears(12).gender(User.Gender.FEMALE).notes("Meditasyon ve farkindalik koçu").hourlyRate(420.0).build(),
                Trainer.builder().firstName("Zeynep").lastName("Celik").email("zeynep.celik@plates.com").specialization("Functional Training").experienceYears(6).gender(User.Gender.FEMALE).notes("HIIT ve yuksek yogunluklu antrenman uzmani").hourlyRate(310.0).build(),
                Trainer.builder().firstName("Elif").lastName("Yildiz").email("elif.yildiz@plates.com").specialization("Stretching").experienceYears(4).gender(User.Gender.FEMALE).notes("Dans ve hareketlilik uzmani").hourlyRate(240.0).build(),
                Trainer.builder().firstName("Selin").lastName("Arslan").email("selin.arslan@plates.com").specialization("Grup Dersleri").experienceYears(8).gender(User.Gender.FEMALE).notes("Kardiyo dans egitmeni").hourlyRate(340.0).build()
        );

        trainerRepository.saveAll(maleTrainers);
        trainerRepository.saveAll(femaleTrainers);
    }

    private void seedMembershipPackages() {
        if (membershipPackageRepository.count() > 0) return;

        List<MembershipPackage> packages = List.of(
                MembershipPackage.builder().name("Standart Aylik").description("Tum grup derslerine ve standart imkanlara erisim").packageType(MembershipPackage.PackageType.STANDARD).price(899.0).durationMonths(1).sessionCount(12).hasPersonalTrainer(false).build(),
                MembershipPackage.builder().name("Standart 3 Aylik").description("3 aylik standart paket, ek avantajlarla").packageType(MembershipPackage.PackageType.STANDARD).price(2399.0).durationMonths(3).sessionCount(36).hasPersonalTrainer(false).build(),
                MembershipPackage.builder().name("Gold Aylik").description("4 kisisel egitmen seansi dahil premium erisim").packageType(MembershipPackage.PackageType.GOLD).price(1499.0).durationMonths(1).sessionCount(16).hasPersonalTrainer(true).build(),
                MembershipPackage.builder().name("Gold 3 Aylik").description("3 aylik gold paket, oncelikli randevu hakki").packageType(MembershipPackage.PackageType.GOLD).price(3999.0).durationMonths(3).sessionCount(48).hasPersonalTrainer(true).build(),
                MembershipPackage.builder().name("Platinum Yillik").description("Sinirsiz erisim, kisisel egitmen ve VIP ayricaliklar").packageType(MembershipPackage.PackageType.PLATINUM).price(11999.0).durationMonths(12).sessionCount(200).hasPersonalTrainer(true).build()
        );

        membershipPackageRepository.saveAll(packages);
    }

    private void seedServices() {
        if (pilatesServiceRepository.count() > 0) return;

        List<PilatesService> services = List.of(
                PilatesService.builder().name("Reformer Pilates").description("Reformer makineleri ile gucle ve esneklik kazandiran tam vucut antrenmani").durationMinutes(60).price(200.0).maxParticipants(6).build(),
                PilatesService.builder().name("Grup Dersleri").description("Tum seviyelere uygun, yuksek enerjili grup fitness dersleri").durationMinutes(45).price(100.0).maxParticipants(20).build(),
                PilatesService.builder().name("Yoga").description("Nefes, hareket ve meditasyona odaklanan beden-zihin pratigi").durationMinutes(75).price(150.0).maxParticipants(15).build(),
                PilatesService.builder().name("Stretching").description("Esnekligi artirmak ve toparlanmayi hizlandirmak icin derin esneme seanslari").durationMinutes(30).price(80.0).maxParticipants(10).build(),
                PilatesService.builder().name("Functional Training").description("Gunluk hayat aktivitelerini gelistirmeye yonelik hareket temelli antrenman").durationMinutes(50).price(180.0).maxParticipants(8).build()
        );

        pilatesServiceRepository.saveAll(services);
    }

    private void seedAdminUser() {
        if (userRepository.existsByEmail("admin@plates.com")) return;

        User admin = User.builder()
                .email("admin@plates.com")
                .password(passwordEncoder.encode("admin123"))
                .firstName("System")
                .lastName("Administrator")
                .phone("5551234567")
                .gender(User.Gender.MALE)
                .notes("Default admin account")
                .role(User.Role.ADMIN)
                .build();

        userRepository.save(admin);
    }
}
