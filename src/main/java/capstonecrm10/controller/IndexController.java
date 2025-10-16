package capstonecrm10.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import capstonecrm10.entity.Tasks;
import capstonecrm10.service.TaskService;

@WebServlet(name="indexController", urlPatterns = {"/index"})
public class IndexController extends HttpServlet {
	private TaskService taskService = new TaskService();
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		List<Tasks> taskList = taskService.getAllTasks();

		System.out.println("taskList:   "+ taskList.size());

		int total = taskList.size();
		int countNotStart = 0, countInProgress = 0, countDone = 0;

		for (Tasks t : taskList) {
		    if (t.getStatus_id() == 1) {
		        countNotStart++;
		    } else if (t.getStatus_id() == 2) {
		        countInProgress++;
		    } else if (t.getStatus_id() == 3) {
		        countDone++;
		    }
		}

		req.setAttribute("countNotStart", countNotStart);
		req.setAttribute("countInProgress", countInProgress);
		req.setAttribute("countDone", countDone);
		req.getRequestDispatcher("index.jsp").forward(req, resp);
	}
}
