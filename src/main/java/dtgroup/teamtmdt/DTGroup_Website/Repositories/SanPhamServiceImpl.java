package dtgroup.teamtmdt.DTGroup_Website.Repositories;

import dtgroup.teamtmdt.DTGroup_Website.Models.SanPham;
import dtgroup.teamtmdt.DTGroup_Website.Services.SanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SanPhamServiceImpl implements SanPhamService {
    @Autowired
    private SanPhamRepository sanPhamRepository;

    @Autowired
    public SanPhamServiceImpl(SanPhamRepository sanPhamRepository) {
        this.sanPhamRepository = sanPhamRepository;
    }

    @Autowired
    public List<SanPham> getAllSanPham() {
        return sanPhamRepository.findAll();
    }
}
