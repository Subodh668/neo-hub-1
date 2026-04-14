package com.neospark.neohub.controller.admin;

import com.neospark.neohub.dao.PromoCodeDao;
import com.neospark.neohub.dao.PromoCodeDaoImpl;
import com.neospark.neohub.model.PromoCode;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@WebServlet("/admin/promoCodes")
public class AdminPromoCodeServlet extends HttpServlet {

    private PromoCodeDao promoCodeDao;

    @Override
    public void init() throws ServletException {
        promoCodeDao = new PromoCodeDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        switch (action != null ? action : "list") {
            case "delete":
                handleDelete(request, response);
                break;
            case "toggle":
                handleToggle(request, response);
                break;
            default:
                showPromoCodeList(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("add".equals(action)) {
            handleAdd(request, response);
        } else if ("edit".equals(action)) {
            handleEdit(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/admin/promoCodes");
        }
    }

    private void showPromoCodeList(HttpServletRequest request,
                                    HttpServletResponse response)
            throws ServletException, IOException {

        List<PromoCode> promoCodes = promoCodeDao.getAllPromoCodes();
        request.setAttribute("promoCodes", promoCodes);
        request.getRequestDispatcher("/WEB-INF/views/admin/promoCodes.jsp")
               .forward(request, response);
    }

    private void handleAdd(HttpServletRequest request,
                            HttpServletResponse response)
            throws IOException, ServletException {

        PromoCode p = buildPromoFromRequest(request);

        if (promoCodeDao.addPromoCode(p)) {
            response.sendRedirect(request.getContextPath()
                    + "/admin/promoCodes?success=Promo code added!");
        } else {
            request.setAttribute("error", "Failed to add promo code. Code may already exist.");
            showPromoCodeList(request, response);
        }
    }

    private void handleEdit(HttpServletRequest request,
                             HttpServletResponse response)
            throws IOException, ServletException {

        int id = Integer.parseInt(request.getParameter("promoId"));
        PromoCode p = buildPromoFromRequest(request);
        p.setId(id);

        if (promoCodeDao.updatePromoCode(p)) {
            response.sendRedirect(request.getContextPath()
                    + "/admin/promoCodes?success=Promo code updated!");
        } else {
            request.setAttribute("error", "Failed to update promo code.");
            showPromoCodeList(request, response);
        }
    }

    private void handleDelete(HttpServletRequest request,
                               HttpServletResponse response) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        promoCodeDao.deletePromoCode(id);
        response.sendRedirect(request.getContextPath() + "/admin/promoCodes");
    }

    private void handleToggle(HttpServletRequest request,
                               HttpServletResponse response) throws IOException {
        int     id       = Integer.parseInt(request.getParameter("id"));
        boolean isActive = Boolean.parseBoolean(request.getParameter("status"));
        promoCodeDao.toggleStatus(id, !isActive);
        response.sendRedirect(request.getContextPath() + "/admin/promoCodes");
    }

    private PromoCode buildPromoFromRequest(HttpServletRequest request) {
        PromoCode p = new PromoCode();
        p.setCode(request.getParameter("code"));
        p.setDescription(request.getParameter("description"));
        p.setDiscountPercent(new BigDecimal(request.getParameter("discountPercent")));

        String maxDiscount = request.getParameter("maxDiscountAmount");
        if (maxDiscount != null && !maxDiscount.isEmpty())
            p.setMaxDiscountAmount(new BigDecimal(maxDiscount));

        String minOrder = request.getParameter("minOrderAmount");
        if (minOrder != null && !minOrder.isEmpty())
            p.setMinOrderAmount(new BigDecimal(minOrder));

        String usageLimit = request.getParameter("usageLimit");
        p.setUsageLimit(usageLimit != null && !usageLimit.isEmpty()
                ? Integer.parseInt(usageLimit) : 0);

        String expiryDate = request.getParameter("expiryDate");
        if (expiryDate != null && !expiryDate.isEmpty())
            p.setExpiryDate(LocalDate.parse(expiryDate));

        return p;
    }
}