package controller.bodyRecord;

import java.sql.Date;
import controller.Controller;
import controller.utils.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.service.BodyRecordManager;

/** GET /bodyRecord/list → bodyRecordList.jsp */
public class ListBodyRecordController implements Controller {
    private final BodyRecordManager manager = BodyRecordManager.getInstance();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
		HttpSession session = request.getSession();
		if (!UserSessionUtils.hasLogined(session)) {
			return "redirect:/user/login";
		}
		
    	String userId = UserSessionUtils.getLoginUserId(session);
    	
        Date startDate = null, endDate = null;
        try {
            startDate = BodyRecordParams.toDate(request.getParameter("startDate"));
            endDate = BodyRecordParams.toDate(request.getParameter("endDate"));
        } catch (IllegalArgumentException e) {
            // 날짜 형식이 이상하면 그냥 전체 조회되게.. 아닌가 오류 떠야하나
        }

        request.setAttribute("bodyRecordList", manager.findBodyRecordList(userId, startDate, endDate));
        request.setAttribute("weeklyStats", manager.findWeeklyStats(userId, startDate, endDate));
        request.setAttribute("startDate", startDate);
        request.setAttribute("endDate", endDate);
        return "/bodyRecord/bodyRecordList.jsp";
    }
}