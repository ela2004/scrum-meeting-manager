package tn.scrum.member;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    private final MemberRepository repo;

    public DataInitializer(MemberRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        if (repo.count() > 0)
            return;
        String hash = new BCryptPasswordEncoder().encode("password123");
        repo.saveAll(List.of( // order matters: ids 1 to 5
                new Member("Nour", "Trabelsi", "sm@demo.tn", hash, Role.SCRUM_MASTER),
                new Member("Yassine", "Gharbi", "yassine@demo.tn", hash, Role.DEVELOPER),
                new Member("Ines", "Jlassi", "ines@demo.tn", hash, Role.DEVELOPER),
                new Member("Sara", "Ben Ali", "sara@demo.tn", hash, Role.DEVELOPER),
                new Member("Ahmed", "Mansour", "ahmed@demo.tn", hash, Role.DEVELOPER)));
    }
}
