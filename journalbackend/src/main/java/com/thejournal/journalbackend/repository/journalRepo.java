package com.thejournal.journalbackend.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.thejournal.journalbackend.model.journalModel;
import com.thejournal.journalbackend.util.Constants;
import com.thejournal.journalbackend.util.CustomException;

@Repository

public class journalRepo {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public journalModel RowMapper(ResultSet row) throws SQLException {
        journalModel j = new journalModel();

        j.setId(row.getLong("id"));
        j.setContent(row.getString("content"));
        j.setEmail(row.getString("email"));
        j.setSubject(row.getString("subject"));
        j.setJournalNo(row.getLong("journalno"));
        j.setJournalCreatedAt(row.getObject("journal_createdAt", LocalDate.class));
        j.setJournalUpdatedAt(row.getObject("journal_updatedAt", LocalDate.class));
        j.setJournalRemindAt(row.getObject("journal_remindAt", LocalDate.class));

        return j;
    }

    public boolean create(String email,
            String content, String subject,
            LocalDate journalCreatedAt,
            LocalDate journalUpdatedAt) {

        String sql = String.format("""
            INSERT INTO %s
            (email,content,subject,journal_createdAt,journal_updatedAt)
            VALUES(?,?,?,?,?);
            """, Constants.TableName.JOURNAL);

        int rows = jdbcTemplate.update(sql, email, content, subject, journalCreatedAt, journalUpdatedAt);
        if (rows == 0) {
            throw new CustomException(404, "Failed to Create Record!");
        }

        return true;

        /**sql = String.format("""
                SELECT journalno FROM %s
                WHERE subject = ?;
                """, Constants.TableName.JOURNAL);

        List<Long> journalNo = jdbcTemplate.query(sql, (row, rn) -> row.getLong("id"), subject);

        return journalNo.get(0);**/

    }

    public long getIdbyjournalNo(long journalNo){
        String sql = String.format("""
                SELECT id FROM %s
                WHERE journalno = ?;
                """, Constants.TableName.JOURNAL);

                List<Long> id = jdbcTemplate.query(sql, (row,rn)->row.getLong("id"),journalNo);
                if(id.isEmpty()){
                    throw new CustomException(404,"Id or Journal No doesnot exist!");
                }
                return id.get(0);
    }

    //This method can be used to check if the person exists and return the id if he exists
    public long getId(String email) {
        String sql = String.format("""
                SELECT id from %s
                WHERE email = ?;
                """, Constants.TableName.JOURNAL);

        List<Long> id = jdbcTemplate.query(sql, (row, rn) -> row.getLong("id"), email);
        if (id.isEmpty()) {
            return 0;
        } else {
            return id.get(0);
        }
    }

    public boolean setjournalId(String email,String subject,long id){
        String sql=String.format("""
                UPDATE %s
                SET
                id = ?
                WHERE SUBJECT = ?
                AND email = ?;
                """,Constants.TableName.JOURNAL);

                int rows = jdbcTemplate.update(sql,id,subject,email);
                if(rows==0){
                    throw new CustomException(404,"Failed to Create Registration Number");
                }

                return true;
    }

    public String getEmail(long id) {
        String sql = String.format("""
                SELECT email from %s
                WHERE id = ?;
                """, Constants.TableName.JOURNAL);

        List<String> email = jdbcTemplate.query(sql, (row, rn) -> row.getString("email"), id);
        if (email.isEmpty()) {
            throw new CustomException(404, "Failed to Fetch Email");
        } else {
            return email.get(0);
        }
    }

    public List<journalModel> journalRecord(long id,long journalNo) {

        String sql = String.format("""
                                    SELECT * FROM %s
                                    WHERE id = ?   
                                     """, Constants.TableName.JOURNAL);

        List<journalModel> journals = jdbcTemplate.query(sql, (row, rn) -> RowMapper(row), id);

        if (journals.isEmpty()) {
            throw new CustomException(404, "No Records Exists");
        }

        return journals;

    }

    public boolean update(String subject, String content, long id,long journalNo) {

        String sql;
        if (subject != null) {
            sql = String.format("""
                    UPDATE %s 
                    SET 
                    subject = ?
                    WHERE id = ?
                    """, Constants.TableName.JOURNAL);

            int rows = jdbcTemplate.update(sql, subject, id);
            if (rows == 0) {
                throw new CustomException(404, "Failed to Update Subject!");
            }

        } else if (content != null) {

            sql = String.format("""
                    UPDATE %s 
                    SET 
                    content = ?
                    WHERE id = ?
                    """, Constants.TableName.JOURNAL);

            int rows = jdbcTemplate.update(sql, content, id);
            if (rows == 0) {
                throw new CustomException(404, "Failed to Update Content!");
            }

        } else {
            throw new CustomException(404, "Blank fields cannot updated!");
        }

        return true;

    }

    public boolean delete(long id,long journalNo){
        String sql = String.format("""
                DELETE FROM %s
                WHERE id =?
                AND journalno = ?;
                """,Constants.TableName.JOURNAL);

                int rows = jdbcTemplate.update(sql,id,journalNo);
                if(rows==0){
                    throw new CustomException(404,"Failed to Delete Record!");
                }
                return true;

    }
}
