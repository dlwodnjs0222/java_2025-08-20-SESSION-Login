package controller.session.du;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/")
public class Controller extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public Controller() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String view = null;
		String uri = request.getRequestURI();
		String conPath = request.getContextPath();
		String com = uri.substring(conPath.length());
				
		HttpSession session = request.getSession();
		
		if(com.equals("/") || com.equals("/main")) {
			String userId = (String) session.getAttribute("userId");
		    
		    if (userId != null) {
		    	view = "loginOk.jsp";
		    } else {
				view = "redirect:loginForm.jsp";
			}
		    
		} else if (com.equals("/login")) {
			String id = request.getParameter("id");
		    String pw = request.getParameter("pw");
		    if (id.equals("admin") && pw.equals("1234")) {
		    	
		        session.setAttribute("userId", id);
		        session.setAttribute("userName", "관리자");
		        
		        response.sendRedirect("login_main.jsp"); // 로그인 메인 화면으로
		        return;
		    }
		    
		    if (id.equals("admin") && pw.equals("1234")) {
		        
		        view = "loginOk.jsp";
		        
		    } else {
		    	view = "redirect:loginFail.jsp";
			}
			
		} else if (com.equals("/logout")) {
			
			view = "redirect:loginForm.jsp";
		}
		
		if (view.startsWith("redirect:")) {
			response.sendRedirect(view.substring(9));
		} else {
			request.getRequestDispatcher(view).forward(request, response);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
