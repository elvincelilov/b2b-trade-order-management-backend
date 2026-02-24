package org.b2b_trade_order_management.service;

import lombok.RequiredArgsConstructor;
import org.b2b_trade_order_management.dto.trade_transaction.AdminReportDto;
import org.b2b_trade_order_management.dto.trade_transaction.TradeTransactionResponseDto;
import org.b2b_trade_order_management.dto.user.UserReportDto;
import org.b2b_trade_order_management.entity.User;
import org.b2b_trade_order_management.mapper.TradeTransactionMapper;
import org.b2b_trade_order_management.repository.TradeTransactionRepository;
import org.b2b_trade_order_management.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ReportService {


    private final TradeTransactionRepository tradeRepository;
    private final UserRepository userRepository;

    public AdminReportDto getAdminReport() {

        LocalDate today = LocalDate.now();

        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atTime(23,59,59);

        LocalDateTime startOfMonth =
                today.withDayOfMonth(1).atStartOfDay();

        LocalDateTime endOfMonth =
                today.plusMonths(1)
                        .withDayOfMonth(1)
                        .atStartOfDay()
                        .minusSeconds(1);

        AdminReportDto dto = new AdminReportDto();

        dto.setDailyVolume(
                safe(tradeRepository.getVolumeBetween(startOfDay, endOfDay)));

        dto.setMonthlyVolume(
                safe(tradeRepository.getVolumeBetween(startOfMonth, endOfMonth)));

        dto.setTotalTrades(tradeRepository.getTotalTradeCount());

        dto.setTotalVolume(
                safe(tradeRepository.getTotalVolume()));

        return dto;
    }


    public UserReportDto getUserReport(String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        LocalDate today = LocalDate.now();

        LocalDateTime startOfMonth =
                today.withDayOfMonth(1).atStartOfDay();

        LocalDateTime endOfMonth =
                today.plusMonths(1)
                        .withDayOfMonth(1)
                        .atStartOfDay()
                        .minusSeconds(1);

        UserReportDto dto = new UserReportDto();

        dto.setTotalVolume(
                safe(tradeRepository.getUserTotalVolume(user.getId())));

        dto.setMonthlyVolume(
                safe(tradeRepository.getUserVolumeBetween(
                        user.getId(), startOfMonth, endOfMonth)));

        dto.setTotalTrades(
                tradeRepository.getUserTradeCount(user.getId()));

        return dto;
    }

    public Page<TradeTransactionResponseDto> getUserHistory(
            String username,
            Pageable pageable) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return tradeRepository
                .findUserHistory(user.getId(), pageable)
                .map(TradeTransactionMapper::toDto);
    }

    public Page<TradeTransactionResponseDto> getAdminHistory(Pageable pageable) {

        return tradeRepository
                .findAll(pageable)
                .map(TradeTransactionMapper::toDto);
    }

    private BigDecimal safe(BigDecimal value) {
        return value != null ? value : BigDecimal.ZERO;
    }
}
