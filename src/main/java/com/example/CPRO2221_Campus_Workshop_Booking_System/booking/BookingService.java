package com.example.CPRO2221_Campus_Workshop_Booking_System.booking;

import com.example.CPRO2221_Campus_Workshop_Booking_System.Workshop;
import com.example.CPRO2221_Campus_Workshop_Booking_System.WorkshopNotFoundException;
import com.example.CPRO2221_Campus_Workshop_Booking_System.WorkshopRepository;
import com.example.CPRO2221_Campus_Workshop_Booking_System.user.AppUser;
import com.example.CPRO2221_Campus_Workshop_Booking_System.user.AppUserRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class BookingService {

    private final WorkshopRepository workshopRepository;
    private final AppUserRepository appUserRepository;
    private final BookingRepository bookingRepository;

    public BookingService(WorkshopRepository workshopRepository,
                          AppUserRepository appUserRepository,
                          BookingRepository bookingRepository) {
        this.workshopRepository = workshopRepository;
        this.appUserRepository = appUserRepository;
        this.bookingRepository = bookingRepository;
    }

    public List<Booking> findAll() {
        return bookingRepository.findAll(Sort.by("id")).stream()
                .toList();
    }

    public boolean alreadyBookedIt(Long workshopId, Long appUserId)
    {
        if(bookingRepository
                .existsByWorkshop_IdAndAppUser_Id(workshopId, appUserId)){
            return true;
        }else{
            return false;
        }
    }

    @Transactional
    public Booking bookWorkshop(Long workshopId, Long appUserId) {
        Workshop workshop = workshopRepository.findById(workshopId)
                .orElseThrow(() -> new WorkshopNotFoundException(workshopId));
        AppUser appUser = appUserRepository.findById(appUserId)
                .orElseThrow(() -> new BookingRuleException("User not found."));
        boolean alreadyBookedIt = bookingRepository
                .existsByWorkshop_IdAndAppUser_Id(workshopId, appUserId);
        if (alreadyBookedIt) {
            throw new BookingRuleException("You have already booked this workshop.");
        }
        long activeBookings = bookingRepository.countByWorkshop_Id(workshopId);
        if (activeBookings >= workshop.getCapacity()) {
            throw new BookingRuleException("This workshop is full.");
        }

        LocalDateTime bookingDate = LocalDateTime.now();
        Booking booking = new Booking(appUser, workshop, bookingDate);
        return bookingRepository.save(booking);
    }

    @Transactional
    public boolean cancelBooking(Long bookingId, Long appUserId) {
        Booking booking = bookingRepository.findByIdAndAppUser_Id(bookingId, appUserId)
                .orElseThrow(() -> new BookingNotFoundException(bookingId));

        bookingRepository.deleteById(bookingId);
        return true;
    }

    public List<Booking> getBookingsForAppUser(Long appUserId) {
        return bookingRepository.findByAppUser_Id_OrderByBookedAtDescIdDesc(appUserId);
    }



    public List<Booking> getAllBookingsByWorkshop(Long workshopId) {
        return bookingRepository.findByWorkshop_Id_OrderByBookedAtDescIdDesc(workshopId);
    }
}
