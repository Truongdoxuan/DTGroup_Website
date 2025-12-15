package dtgroup.teamtmdt.DTGroup_Website.Services;

import dtgroup.teamtmdt.DTGroup_Website.Models.SanPham;
import dtgroup.teamtmdt.DTGroup_Website.Repositories.SanPhamRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public interface SanPhamService {
    List<SanPham> getAllSanPham();
}
