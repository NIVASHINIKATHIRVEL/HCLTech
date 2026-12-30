package repository;

public class DatabaseUserRepository implements UserRepository {

    @Override
    public void save(String name) {

        System.out.println(
            "User saved to database: " + name
        );
    }
}