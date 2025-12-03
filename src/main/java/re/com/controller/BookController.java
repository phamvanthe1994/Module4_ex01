package re.com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import re.com.model.Book;
import re.com.service.BookService;

import java.util.List;

@Controller
@RequestMapping("/bookController")
public class BookController {
    @Autowired
    BookService bookService;

    @GetMapping("/findAll")
    public String findAll(Model model,
                          @RequestParam(defaultValue = "1") int pageNumber,
                          @RequestParam(defaultValue = "5") int pageSize) {
        List<Book> books = bookService.findAll(pageNumber, pageSize);
        long total = bookService.countAll();
        int totalPage = (int) Math.ceil((double) total / pageSize);
        model.addAttribute("books", books);
        model.addAttribute("pageNumber", pageNumber);
        model.addAttribute("pageSize", pageSize);
        model.addAttribute("totalPage", totalPage);
        return "/book";
    }

}
