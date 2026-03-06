package service.cart.clear;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.cart.CartDAO;
import database.manager.DbManager;
import model.User;

@RequestScoped
public class ClearCartService {
    @Inject
    private DbManager dbManager;

    @Inject
    private CartDAO cartDAO;

    public ClearCartResult execute(ClearCartCommand command, User user) throws SQLException {
        try {
            dbManager.beginTransaction();

            cartDAO.deleteByUserId(user.getId());

            dbManager.commitTransaction();
            return new ClearCartResult();
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
