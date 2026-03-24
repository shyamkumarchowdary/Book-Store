package Book.Book1.controller;

import Book.Book1.service.MyBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class MyBookListController {

    @Autowired
    private MyBookService bookService;

    @GetMapping("/deleteMyList/{id}")
    public String deleteMyList(@PathVariable int id){
        bookService.deleteById(id);
        return "redirect:/my_books";
    }
}
