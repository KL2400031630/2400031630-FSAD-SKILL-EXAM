package com.klef.fsad.exam.HibernateTransport;

import javax.persistence.*;

@Entity
public class Transport {

@Id
@GeneratedValue
public int id;

public String name;
public String date;
public String status;

}