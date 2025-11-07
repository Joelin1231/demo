package com.cathay.financial.beck.demo.service;
import com.cathay.financial.beck.demo.entity.Currency;
import com.cathay.financial.beck.demo.repository.CurrencyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CurrencyService {
    @Autowired
    private CurrencyRepository currencyRepository;

    public List<Currency> getAllCurrencies() {
        return currencyRepository.findAll();
    }

    public Optional<Currency> getCurrencyByCode(String code) {
        return currencyRepository.findByCode(code);
    }

    public Currency createCurrency(Currency currency) {
        return currencyRepository.save(currency);
    }

    public Optional<Currency> updateCurrency(String code, Currency updatedCurrency) {
        return currencyRepository.findByCode(code).map(currency -> {
            currency.setChineseName(updatedCurrency.getChineseName());
            return currencyRepository.save(currency);
        });
    }

    public boolean deleteCurrency(String code) {
        if (currencyRepository.existsById(code)) {
            currencyRepository.deleteById(code);
            return true;
        }
        return false;
    }

}