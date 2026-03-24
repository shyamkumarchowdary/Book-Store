package Book.Book1.controller;

import Book.Book1.entity.Book;
import Book.Book1.entity.MyBookList;
import Book.Book1.service.BookService;
import Book.Book1.service.MyBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class MyBookController {

    @Autowired
    private MyBookService myBookService;

    @Autowired
    private BookService bookService;

    @GetMapping("/")
    public String home(){
        return "home";
    }

//    @GetMapping("/book_register")
//    public String bookRegister(){
//        return "bookRegister";
//    }

    @GetMapping("/admin")
    public String bookAdmin(){
        return "root";
    }

    @GetMapping("/editBook")
    public String editBook(){
        return "redirect:/available_books1";
    }

    @GetMapping("/addBook")
    public String addBook(){
        return "bookRegister";
    }

    @GetMapping("/available_books")
    public ModelAndView getAllBook(){
        List<Book> list=bookService.getAllBook();
        ModelAndView mv = new ModelAndView();
        mv.addObject("book",list);
        mv.setViewName("bookList");
        return mv;
    }

    @GetMapping("/available_books1")
    public ModelAndView getAllBook1(){
        List<Book> list=bookService.getAllBook();
        ModelAndView mv = new ModelAndView();
        mv.addObject("book",list);
        mv.setViewName("bookList1");
        return mv;
    }

    @PostMapping("/save")
    public String addBook(@ModelAttribute Book b){
        bookService.save(b);
        return "redirect:/available_books";
    }

    @GetMapping("/my_books")
    public String getMyBooks(Model model){
        List<MyBookList> list=myBookService.getAllMyBooks();
        model.addAttribute("book",list);
        return "myBooks";
    }

    @RequestMapping("/mylist/{id}")
    public String getMyList(@PathVariable int id){
        Book b=bookService.getBookById(id);
        MyBookList mb = new MyBookList(b.getId(),b.getName(),b.getAuthor(),b.getPrice());
        myBookService.saveMyBooks(mb);
        return "redirect:/my_books";
    }

    @RequestMapping("/editBook/{id}")
    public String editBook(@PathVariable int id, Model model){
        Book  b = bookService.getBookById(id);
        model.addAttribute("book", b);
        return "bookEdit";
    }

    @RequestMapping("/deleteBook/{id}")
    public String deleteBook(@PathVariable int id){
        bookService.deleteById(id);
        return "redirect:/available_books";
    }
}
