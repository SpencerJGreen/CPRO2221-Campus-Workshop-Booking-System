package com.example.CPRO2221_Campus_Workshop_Booking_System.booking;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;



public interface BookingRepository extends JpaRepository<Booking, Long> {
//    How many seats have we booked?
    long countByWorkshop_Id(Long workshopId);

//    Has anyone booked this Workshop?
    boolean existsByWorkshop_Id(Long workshopId);

//    Has this user booked this workshop already?
    boolean existsByWorkshop_IdAndAppUser_Id(long workshopId, Long appUserId);

    Optional<Booking> findByIdAndAppUser_Id(Long id, Long appUserId);

    @EntityGraph(attributePaths = "appUser")
    List<Booking> findByWorkshop_Id_OrderByBookedAtDescIdDesc(Long workshopId);

    @EntityGraph(attributePaths = "workshop")
    List<Booking> findByAppUser_Id_OrderByBookedAtDescIdDesc(Long appUserId);
}