package com.yunlc.agentos.chatui;

import java.util.Date;
import java.util.UUID;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.yunlc.agentos.chatui.util.CryptoUtil;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class HomeController {
    
    @GetMapping({"", "/", "/index"})
    public String index(Model model) {
        model.addAttribute("name", "test");
        return "index";
    }

    @GetMapping({"chat"})
    public String chat(Model model, HttpServletRequest request, HttpServletResponse response) {

        // 检查是否有clientId的cookie, 用于对话上下文处理
        String wsClientId = "";
        Cookie[] cookies = request.getCookies();
        for (Cookie c : cookies) {
            if (c.getName().equalsIgnoreCase("wsClientId")) {
                wsClientId = c.getValue();
                break;
            }
        }

        if (wsClientId.isEmpty()) {
            wsClientId = UUID.randomUUID().toString();
            Cookie cookie = new Cookie("wsClientId", wsClientId);
            cookie.setMaxAge(10 * 365 * 24 * 60 * 60); // 1年
            cookie.setPath("/");
            response.addCookie(cookie);
        }
        
        String ts = new Date().getTime() / 1000 + "";
        String signText = String.format("%s-%s-%s", wsClientId, ts, Constants.ENCRYPT_KEY);

        // 放在wsurl内
        model.addAttribute("ts", ts);
        model.addAttribute("sign", CryptoUtil.MD5(signText));

        return "chat";
    }

}
