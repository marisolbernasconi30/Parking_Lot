package com.example.parkinglot.entity;



import jakarta.persistence.*;

@Entity
@Table(name = "payment")

public class Payment {
    
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_payment")
    private Long idPayment;
    private double cost;
    @Column(name = "is_paid")
    private boolean isPaid = false;

     
    @OneToOne
    //@Column(name = "reserve_id_reserve") lo comentamos porque no compilaba, me mostraba el error: 
    /*
    ERROR 7076 --- [parkinglot] [           main] o.s.boot.SpringApplication               : Application run failed
    org.springframework.beans.factory.BeanCreationException: Error creating bean with name 'entityManagerFactory' 
    defined in class path resource [org/springframework/boot/hibernate/autoconfigure/HibernateJpaConfiguration.class]: 
    Property 'com.example.parkinglot.entity.Payment.reserve' is a '@OneToOne' association and may not use '@Column' 
    to specify column mappings (use '@PrimaryKeyJoinColumn' instead)
    */
    @PrimaryKeyJoinColumn(name = "reserve_id_reserve") // aca pruebo hacerle caso
    private Reserve reserve;


    public Payment(){}

    public Payment(Long idPayment, double cost ,boolean isPaid ){
        this.idPayment = idPayment;
        this.cost = cost;
        this.isPaid = isPaid;
    }


    public Long getIdPayment() {
        return idPayment;
    }

    public void setIdPayment(Long idPayment) {
        this.idPayment = idPayment;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setPaid(boolean paid) {
        isPaid = paid;
    }

    public Reserve getReserve() {
        return reserve;
    }

    public void setReserve(Reserve reserve) {
        this.reserve = reserve;
    }

   
}
