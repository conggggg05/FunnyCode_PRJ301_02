package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name="CalculateServlet", urlPatterns={"/process"})
public class CalculateServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        String error = "";
        String num1_raw = request.getParameter("num1");
        String num2_raw = request.getParameter("num2");
        String phepTinh = request.getParameter("pheptinh");
        double result = 0;
        double num1;
        double num2;
        try{
            num1 = Double.parseDouble(num1_raw);
            num2 = Double.parseDouble(num2_raw);
        }catch(Exception e){
            error = "Please enter number !";
            request.setAttribute("err", error);
            request.getRequestDispatcher("index.jsp").forward(request, response);
            return;
        }
        switch(phepTinh){ 
            case "+": 
                result = num1 + num2;
                break;
            case "-": 
                result = num1 - num2;
                break;
            case "x": 
                result = num1 * num2;
                break;
            case ":": 
                if (num2 != 0)
                result = num1 / num2;
                else {
                    error = "Can not divide for 0 !";
                }
                break;
        }
        
        request.setAttribute("res", result);
        request.setAttribute("err", error);
        
        request.getRequestDispatcher("index.jsp").forward(request, response);
 
    } 

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
    }

}
