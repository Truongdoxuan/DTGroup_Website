package dtgroup.teamtmdt.DTGroup_Website.Repositories;

import dtgroup.teamtmdt.DTGroup_Website.Models.SanPham;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SanPhamRepository extends JpaRepository<SanPham, Integer> {

}
