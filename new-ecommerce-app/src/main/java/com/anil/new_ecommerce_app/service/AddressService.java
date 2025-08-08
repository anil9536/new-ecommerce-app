package com.anil.new_ecommerce_app.service;

import com.anil.new_ecommerce_app.Dtos.AddressDTO;
import com.anil.new_ecommerce_app.entity.User;

import java.util.List;

public interface AddressService {
    AddressDTO createAddress(AddressDTO addressDTO, User user);

    List<AddressDTO> getAddresses();

    AddressDTO getAddressesById(Long addressId);

    List<AddressDTO> getUserAddresses(User user);

    AddressDTO updateAddress(Long addressId, AddressDTO addressDTO);

    public String deleteAddress(Long addressId);
}

