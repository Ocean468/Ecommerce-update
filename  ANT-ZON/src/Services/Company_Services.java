package Services;

import Modal.Company;
import Repository.Company_Repo;

import java.sql.SQLException;
import java.util.List;

public class Company_Services {

    public static List<Company> getAllCompanies() throws SQLException {
        try {
            Company_Repo companyRepo = new Company_Repo();
            return companyRepo.getAllExistingComapny();
        } catch (SQLException e) {
            throw e; 
        } catch (Exception e) {
            throw new SQLException(e); 
        }
    }
}
