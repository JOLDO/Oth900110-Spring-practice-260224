package com.busanit501.oth900110.controller;

import com.busanit501.oth900110.dto.TodoDTO;
import com.busanit501.oth900110.service.TodoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/todo")
@Log4j2
@RequiredArgsConstructor
public class TodoController {

    private final TodoService todoService;

    @RequestMapping("/list")
    public void list(Model model) {
        log.info("todo list....");
        List<TodoDTO> dtoList = todoService.getAll();
        model.addAttribute("dtoList",dtoList);
    }

    @GetMapping({"/read", "/modify"})
    public void read(Long tno, Model model) {
        log.info("todo read...");
        TodoDTO todoDTO = todoService.getOne(tno);
        model.addAttribute("dto", todoDTO);
        log.info("출력");
    }

    @PostMapping("/modify")
    public String postModify(@Valid TodoDTO dto,
                         BindingResult bindingResult,
                         RedirectAttributes redirectAttributes) {
        log.info("출력 todo modify..." + dto);

        if(bindingResult.hasErrors()) {
            log.info("유효성 오류가 있습니다.");
            redirectAttributes.addFlashAttribute("errors", bindingResult.getAllErrors());
            redirectAttributes.addAttribute("tno", dto.getTno());
            return "redirect:/todo/modify";
        }

        todoService.modify(dto);
        return "redirect:/todo/list";
    }

    @PostMapping("/delete")
    public String delete(Long tno, RedirectAttributes redirectAttributes) {
        log.info("삭제 포스트 처리 작업");
        log.info("출력 삭제할 tno번호 확인 : " + tno);

        todoService.remove(tno);

        return "redirect:/todo/list";
    }

    @GetMapping("/register")
    public void getRegister() {
        log.info("출력 todo register..get!");
    }

    @PostMapping("/register")
    public String postRegister(@Valid TodoDTO todoDTO,
                               BindingResult bindingResult,
                               RedirectAttributes redirectAttributes) {
        log.info("todo register..post!");
        log.info("todoDTO : " + todoDTO);

        //유효성 체크
        if(bindingResult.hasErrors()) {
            log.info("유효성 오류가 있습니다.");
            redirectAttributes.addFlashAttribute("errors", bindingResult.getAllErrors());
            return "redirect:/todo/register";
        }

        //서비스의 도움을 받아서, 화면으로 부터 전달 받은 데이터를 전달
        todoService.register(todoDTO);
        log.info("유효성 통과한 데이터.");
        return "redirect:/todo/list";
    }
}
