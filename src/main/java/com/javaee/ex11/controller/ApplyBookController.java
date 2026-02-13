package com.javaee.ex11.controller;

import com.javaee.ex11.mapper.ApplyBookMapper;
import com.javaee.ex11.mapper.UserMapper;
import com.javaee.ex11.po.ApplyBook;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.text.SimpleDateFormat;
import java.util.Calendar;

// 定义教材申请相关的控制器类，处理教材申请的编辑、审批、入库等请求
@Controller
// 配置该控制器的基础请求路径：所有接口需以 /apply 开头（如 /apply/to_edit_apply_book）
@RequestMapping("/apply")
public class ApplyBookController {

    // 注入ApplyBookMapper接口，MyBatis操作apply_book表的数据库CRUD
    @Autowired
    private ApplyBookMapper applyBookMapper;

    // 注入UserMapper接口，用于操作user表的数据库查询
    @Autowired
    private UserMapper userMapper;

    // 配置接口路径
    @RequestMapping("/to_edit_apply_book")
    // 标记接口返回JSON数据而非视图，直接将返回值转为响应体
    @ResponseBody
    public int toEditApplyBook(int applyBookId){
        // 根据申请单ID查询完整的申请记录（从apply_book表）
        ApplyBook applyBook = applyBookMapper.findApplyBookByApplyBookId(applyBookId);
        // 返回该申请记录中的申请数量
        return applyBook.getApplyCount();
    }

    @RequestMapping("/edit_apply_book")
    public String editApplyBook(ApplyBook applyBook){
        // 调用Mapper更新申请单的申请数量，更新apply_book表的apply_count字段
        applyBookMapper.editApplyCount(applyBook);
        // 转发请求到首页带参数page=1、homePage=7，
        return "forward:/to_home_page?page=1&homePage=7";
    }

    @RequestMapping("/approve_apply")
    public String approveApply(ApplyBook applyBook, HttpSession session){
        // 从Session中获取当前登录用户的loginName
        String loginName = (String)session.getAttribute("loginName");
        // 根据loginName查询对应的用户ID
        int userId = userMapper.findUserIdByLoginName(loginName);
        // 设置申请单的审批人ID，将当前登录用户设为审批人
        applyBook.setApprover(userId);
        // 创建SimpleDateFormat类日期格式化对象，指定格式为"年-月-日"
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        // 设置审批日期为当前系统时间
        applyBook.setApproveDate(simpleDateFormat.format(Calendar.getInstance().getTime()));
        // 调用Mapper完成申请单审批，更新apply_book表的approver、approve_date等字段
        applyBookMapper.approveApply(applyBook);
        return "forward:/to_home_page?page=1&homePage=3";
    }

    @RequestMapping("/in_storage_book")
    // 标记接口返回JSON字符串而非视图
    @ResponseBody
    // 定义教材入库接口
    public String inStorageApply(int applyBookId){
        // 新建封装需要更新的字段
        ApplyBook applyBook = new ApplyBook();
        // 设置申请单状态为3（业务约定：3代表已入库）
        applyBook.setApplyStatus(3);
        // 设置需要更新的申请单ID
        applyBook.setApplyBookId(applyBookId);
        // 调用Mapper更新申请单状态，更新apply_book表的apply_status字段，res返回受影响行数
        int res = applyBookMapper.editApplyBookStatus(applyBook);

        return res > 0 ? "SUCCESS" : "FAIL";
    }
}
