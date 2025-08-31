package fit.se.tuan2.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class MessageServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public MessageServlet() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html;charset=UTF-8");

		// Lấy thông điệp từ request
		String message = (String) request.getAttribute("Message");

		// Xuất HTML trả về
		response.getWriter()
				.append("<!DOCTYPE html>")
				.append("<html><head><meta charset='UTF-8'><title>Upload Result</title></head><body>")
				.append("<h2>Upload Result</h2>");

		if (message != null) {
			response.getWriter().append("<p>").append(message).append("</p>");
		} else {
			response.getWriter().append("<p>No message received!</p>");
		}

		response.getWriter().append("</body></html>");
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}
}
