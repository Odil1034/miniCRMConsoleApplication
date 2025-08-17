package uz.pdp.miniCRM.backend.repository.user;

import uz.pdp.miniCRM.backend.dto.LoginDTO;
import uz.pdp.miniCRM.backend.dto.RegistrationDTO;
import uz.pdp.miniCRM.backend.models.user.User;
import uz.pdp.miniCRM.backend.utils.DbUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.UUID;

import static uz.pdp.miniCRM.frontend.util.LogUtils.log;

public class UserRepositoryImp implements UserRepository {

    private static UserRepository userRepository;

    private UserRepositoryImp() {
    }

    public static UserRepository getInstance() {
        if (userRepository == null) {
            userRepository = new UserRepositoryImp();
            return userRepository;
        }
        return userRepository;
    }


    @Override
    public User login(LoginDTO loginDTO) {
        return null;
    }

    @Override
    public boolean save(User user) {
        String query = "INSERT INTO users(full_name, username, gender, password, email, phone_number, is_active, is_email_verified, is_phone_verified, role_id) ";
        try {
            Connection connection = DbUtils.getConnection();
            PreparedStatement statement = connection.prepareStatement(query, new String[]{"username"});

           /* String query = "INSERT INTO users(username, password, full_name, email, " +
                    "gender, phone_number, birth_day)" +
                    "values (%s, %s, %s, %s, %s, %s);"
                            .formatted(dto.getUsername(), dto.getPassword(), dto.getFullName(),
                                    dto.getEmail(), dto.getGender(), dto.getPhoneNumber(), dto.getBirthDay());
            */
            boolean execute = statement.execute(query);
            return execute;
        } catch (SQLException e) {
            log.info("User saving is failed");
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean checkUnique(String strField) {
        String query = "SELECT 1 FROM users WHERE username = ? LIMIT 1";
        try {
            Connection connection = DbUtils.getConnection();
            PreparedStatement statement = connection.prepareStatement(query, new String[]{"username"});

            boolean execute = statement.execute(query);
            return execute;
        } catch (SQLException e) {
            log.info("checking unique for " + strField + " is failed");
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean signup(RegistrationDTO user) {
        String query = ("INSERT INTO users(username, password, full_name, email, gender, phone_number, birth_day) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?);");
        try (
                Connection connection = DbUtils.getConnection();
                PreparedStatement ps = connection.prepareStatement(query)
        ) {
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getFirstName() + user.getLastName());
            ps.setString(4, user.getEmail());
            ps.setString(5, user.getGender());
            ps.setString(6, user.getPhoneNumber());
            ps.setObject(7, user.getBirthDay());

            return ps.execute(query);

        } catch (SQLException e) {
            log.info("User saving is failed");
            throw new RuntimeException(e);
        }
    }

    @Override
    public User update(User user) {
        try (
                Connection connection = DbUtils.getConnection();
                Statement statement = connection.createStatement()
        ) {
            String query = "";
            statement.execute(query);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public boolean delete(UUID id) {
        try (
                Connection connection = DbUtils.getConnection();
                Statement statement = connection.createStatement()
        ) {
            String query = "";
            statement.execute(query);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    @Override
    public User get(UUID id) {
        try (
                Connection connection = DbUtils.getConnection();
                Statement statement = connection.createStatement()
        ) {
            String query = "";
            statement.execute(query);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public List<User> getAll() {
        try (
                Connection connection = DbUtils.getConnection();
                Statement statement = connection.createStatement()
        ) {
            String query = "";
            statement.execute(query);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return List.of();
    }

}
