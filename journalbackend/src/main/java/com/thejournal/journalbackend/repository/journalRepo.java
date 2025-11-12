package com.thejournal.journalbackend.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.thejournal.journalbackend.model.JournalModel;
import com.thejournal.journalbackend.model.UserModel;
import com.thejournal.journalbackend.util.Constants;
import com.thejournal.journalbackend.util.CustomException;

@Repository

public class JournalRepo {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public UserModel RowMapper(ResultSet row) throws SQLException {
        JournalModel j = new JournalModel();

        j.setUserid(row.getLong("userid"));
        j.setContent(row.getString("content"));
        j.setEmail(row.getString("email"));
        j.setSubject(row.getString("subject"));
        j.setJournalNo(row.getLong("journalno"));
        j.setJournalCreatedAt(row.getObject("journal_createdAt", LocalDate.class));
        j.setJournalUpdatedAt(row.getObject("journal_updatedAt", LocalDate.class));
        j.setJournalRemindAt(row.getObject("journal_remindAt", LocalDate.class));

        UserModel u = new UserModel();
        u.setEmail(row.getString("email"));
        u.setName(row.getString("name"));
        u.setPassword(row.getString("password"));
        u.setUserid(row.getLong("userid"));
        u.setUsercreatedAt(row.getObject("user_createdAt", LocalDate.class));
        u.setJournal(List.of(j));

        return u;

    }

    public boolean create(String email,
            String content, String subject,
            long userid) {

        String sql = String.format("""
            INSERT INTO %s
            (email,content,subject,userid)
            VALUES(?,?,?,?);
            """, Constants.TableName.JOURNAL);

        int rows = jdbcTemplate.update(sql, email, content, subject, userid);
        if (rows == 0) {
            throw new CustomException(404, "Failed to Create Record!");
        }

        return true;

    }

    public long getUserIdbyjournalNo(long journalNo) {
        String sql = String.format("""
                SELECT userid FROM %s
                WHERE journalno = ?;
                """, Constants.TableName.JOURNAL);

        List<Long> userid = jdbcTemplate.query(sql, (row, rn) -> row.getLong("userid"), journalNo);
        if (!userid.isEmpty()) {
        } else {
            throw new CustomException(404, "Id or Journal No doesnot exist!");
        }
        return userid.get(0);
    }

    //This method can be used to check if the person exists and return the id if he exists
    public long getUserId(String email) {
        String sql = String.format("""
                SELECT userid from %s
                WHERE email = ?;
                """, Constants.TableName.JOURNAL);

        List<Long> userid = jdbcTemplate.query(sql, (row, rn) -> row.getLong("userid"), email);
        if (userid.isEmpty()) {
            return 0;
        } else {
            return userid.get(0);
        }
    }

    public boolean setjournalId(String email, String subject, long userid) {
        String sql = String.format("""
                UPDATE %s
                SET
                userid = ?
                WHERE subject = ?
                AND email = ?;
                """, Constants.TableName.JOURNAL);

        int rows = jdbcTemplate.update(sql, userid, subject, email);
        if (rows == 0) {
            throw new CustomException(404, "Failed to Create Registration Number");
        }

        return true;
    }

    public String getEmail(long userid) {
        String sql = String.format("""
                SELECT email from %s
                WHERE userid = ?;
                """, Constants.TableName.JOURNAL);

        List<String> email = jdbcTemplate.query(sql, (row, rn) -> row.getString("email"), userid);
        if (email.isEmpty()) {
            throw new CustomException(404, "Failed to Fetch Email");
        } else {
            return email.get(0);
        }
    }

    public List<UserModel> journalRecord(long userid) {

        String sql = String.format("""
            SELECT 
                u.userid,
                u.email,
                u.name,
                u.password,
                u.user_createdAt,
                j.journalno,
                j.subject,
                j.content,
                j.journal_createdAt,
                j.journal_updatedAt,
                j.journal_remindAt
            FROM %s u
            JOIN %s j ON u.userid = j.userid
            WHERE u.userid = ?;
            """, Constants.TableName.USER, Constants.TableName.JOURNAL);

        List<UserModel> journals = jdbcTemplate.query(sql, (row, rn) -> RowMapper(row), userid);

        if (journals.isEmpty()) {
            throw new CustomException(404, "No Records Exist");
        }

        return journals;
    }

    public boolean update(String subject, String content, long userid, long journalNo) {

        String sql;
        if (subject != null) {
            sql = String.format("""
                    UPDATE %s 
                    SET 
                    subject = ?
                    WHERE userid = ?
                    AND journalno = ?;
                    """, Constants.TableName.JOURNAL);

            int rows = jdbcTemplate.update(sql, subject, userid, journalNo);
            if (rows == 0) {
                throw new CustomException(404, "Failed to Update Subject!");
            }

        }
        if (content != null) {

            sql = String.format("""
                    UPDATE %s 
                    SET 
                    content = ?
                    WHERE userid = ?
                    AND journalno = ?;
                    """, Constants.TableName.JOURNAL);

            int rows = jdbcTemplate.update(sql, content, userid, journalNo);
            if (rows == 0) {
                throw new CustomException(404, "Failed to Update Content!");
            }

        }
        if (content == null && subject == null) {
            throw new CustomException(404, "Blank fields cannot updated!");
        }

        return true;

    }

    public List<UserModel> delete(long userid, long journalNo) {
        String sql = String.format("""
                DELETE FROM %s
                WHERE userid =?
                AND journalno = ?;
                """, Constants.TableName.JOURNAL);

        int rows = jdbcTemplate.update(sql, userid, journalNo);
        if (rows == 0) {
            throw new CustomException(404, "Failed to Delete Record!");
        }

        return journalRecord(userid);

    }

    public LocalDate setJournalReminder(LocalDate journalRemindAt, long journalNo, long userid) {
        String sql = String.format("""
                UPDATE %s
                SET 
                journal_remindAt = ?
                WHERE journalno =?
                AND userid = ?;
                """, Constants.TableName.JOURNAL);

        int rows = jdbcTemplate.update(sql, journalRemindAt, journalNo, userid);
        if (rows == 0) {
            throw new CustomException(404, "Failed to set reminder!");

        }

        sql = String.format("""
        SELECT journal_remindAt
        FROM %s
        WHERE journalno = ?
        AND userid = ?;
        """, Constants.TableName.JOURNAL);

        List<LocalDate> remindAt = jdbcTemplate.query(
                sql,
                (rs, rowNum) -> rs.getObject("journal_remindAt", LocalDate.class),
                journalNo,
                userid
        );

        return remindAt.get(0);
    }

    public List<JournalModel> getJournalsToRemind(LocalDate date) {

        String sql = String.format("""
                SELECT email, content, subject , journal_remindAt
                FROM %s
                WHERE journal_remindAt = ?;
                """, Constants.TableName.JOURNAL);

        List<JournalModel> reminder = jdbcTemplate.query(sql, (row, rn) -> {
            JournalModel j = new JournalModel();
            j.setContent(row.getString("content"));
            j.setEmail(row.getString("email"));
            j.setSubject(row.getString("subject"));
            j.setJournalRemindAt(row.getObject("journal_remindAt", LocalDate.class));

            return j;
        }, date);

        return reminder;
    }
}
