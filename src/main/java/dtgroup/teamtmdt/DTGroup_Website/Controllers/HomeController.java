package dtgroup.teamtmdt.DTGroup_Website.Controllers;
import dtgroup.teamtmdt.DTGroup_Website.Services.SanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    //khai bao bien
    private final SanPhamService sanPhamService;

    @Autowired
    public HomeController(SanPhamService sanPhamService) {
        this.sanPhamService = sanPhamService;
    }

    @GetMapping("/home")
    public String Home(Model model) {
        model.addAttribute("sanphams", sanPhamService.getAllSanPham());
        return "views/Home";
    }
    @GetMapping("/MenuItems/Yen")
    public String ItemYen() {
        return "views/menuItems/Yen";
    }
    @GetMapping("/MenuItems/Rong")
    public String ItemRong() {
        return "views/menuItems/Rong";
    }
    @GetMapping("/MenuItems/MyPham")
    public String ItemMyPham() {
        return "views/menuItems/MyPham";
    }
    @GetMapping("/MenuItems/HopQua")
    public String ItemMyHopQuaTienLoi() {
        return "views/menuItems/HopQua";
    }
    @GetMapping("/sanpham")
    public String listSanPham(Model model) {
        var list = sanPhamService.getAllSanPham();
        System.out.println("SO SAN PHAM = " + list.size());
        model.addAttribute("sanphams", list);
        return "views/sanpham-list";
    }
}
