package repository;

import db.HibernateUtil;
import model.entity.UsersEntity;
import org.hibernate.Session;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;



public class LoginRepository {

    Session session = HibernateUtil.getSession();

    public UsersEntity checkUserNameandPassword(String userName, String password) {

        String HQL = "FROM UsersEntity WHERE username = :userName_1 AND password = :password_1";

        UsersEntity usersEntity = session.createQuery(HQL, UsersEntity.class)
                .setParameter("userName_1", userName)
                .setParameter("password_1", password)
                .uniqueResult();

       return usersEntity;
    }
}
