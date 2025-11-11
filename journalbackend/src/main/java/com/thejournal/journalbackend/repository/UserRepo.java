package com.thejournal.journalbackend.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.thejournal.journalbackend.util.Constants;
import com.thejournal.journalbackend.util.CustomException;

@Repository
public class UserRepo {

    @Autowired
    JdbcTemplate jdbcTemplate;

    

    public boolean create(String email, String name, String password) {
        String sql = String.format("""
                INSERT INTO %s 
                (email,name,password)
                VALUES 
                (?,?,?);
                """, Constants.TableName.USER);

        int rows = jdbcTemplate.update(sql, email, name, password);
        if (rows == 0) {
            throw new CustomException(404, "Failed to Create Record");
        }

        // sql = String.format("""
        //         SELECT userid
        //         FROM %s
        //         WHERE email = ?;
        //         """,Constants.TableName.USER);

        // List<Long> userid = jdbcTemplate.query(sql,(row,rn)->row.getLong("userid"),email);
        // if(userid.isEmpty()){
        //     throw new CustomException(404,"Failed to Create");
        // }

        return true;
    }

    public long getUserId(String email) {

        String sql = String.format("""
                SELECT userid 
                FROM %s
                WHERE email =?;
                """, Constants.TableName.USER);

        List<Long> userid = jdbcTemplate.query(sql, (row, rn) -> row.getLong("userid"), email);

        if (userid.isEmpty()) {
            throw new CustomException(404, "No User Exists or Wrong Params");
        }

        return userid.get(0);
    }

    public boolean updatePassword(String password, long userid) {
        if (password == null || password.length() == 0) {
            throw new CustomException(404, "Blank Params Cannot Be Updated!");
        }

        String sql = String.format("""
                UPDATE %s 
                
                SET
                password = ?
                WHERE userid = ?;
                """, Constants.TableName.USER);

        int rows = jdbcTemplate.update(sql, password, userid);

        if (rows == 0) {
            throw new CustomException(404, "Failed to Update!");
        }

        return true;

    }

    public boolean updateEmail(String email, long userid) {
        if (email == null || email.length() == 0) {
            throw new CustomException(404, "Blank Params Cannot be Updated!");
        }

        String sql = String.format("""
                UPDATE %s 
                
                SET
                email = ?
                WHERE userid = ?;
                """, Constants.TableName.USER);

        int rows = jdbcTemplate.update(sql, email, userid);

        if (rows == 0) {
            throw new CustomException(404, "Failed to Update!");
        }

        return true;

    }

}
