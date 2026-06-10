package pe.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import pe.utils.DbUtils;

public class UserDAO {

    public User checklogin(String userID, String password) throws Exception {
        User user = null;
        Connection cn = null;
        ResultSet result = null;
        try {
            // buoc 1: connect sql
            cn = DbUtils.getConnection();
            if (cn != null) {
                // buoc 2
                // viet sql
                String sql = "SELECT [userID],[fullName],[password],[roleID],[status] FROM [UniversityManagement].[dbo].[tblUsers]\n"
                        + "WHERE [userID] = ? AND [password] = ?";
                PreparedStatement ps = cn.prepareStatement(sql);
                // Đổ dữ liệu vào câu lệnh SQL
                ps.setString(1, userID);
                ps.setString(2, password);
                // Thực thi và lấy kết quả
                result = ps.executeQuery();
                //buoc 3: doc data trong bien table
                //Nếu có kết quả, khởi tạo object User
                while( result.next()){
                    String fullName = result.getString("fullName");
                    String roleID = result.getString("roleID");
                    user = new User(userID, fullName, password, roleID, true);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                // buoc 4
                if (cn != null) {
                    cn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return user;
    }
}
