package gateway.rest.controller.hello;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;

@WebServlet("/api")
public class HelloController extends BaseController {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            success(res, HttpServletResponse.SC_OK, "Hello World");
        } catch (Exception e) {
            error(res, e);
        }
    }
}
