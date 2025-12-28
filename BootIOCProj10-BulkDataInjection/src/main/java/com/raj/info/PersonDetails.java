package com.raj.info;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.raj.sbeans.PersonInfo;

import lombok.Data;

@Component
@Data
public class PersonDetails {

	@Autowired
	private PersonInfo info;
}
