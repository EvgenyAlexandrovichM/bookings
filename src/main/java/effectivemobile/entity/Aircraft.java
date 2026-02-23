package effectivemobile.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

@Entity
@Table(name = "aircrafts", schema = "bookings")
public class Aircraft {

    @Id
    @Column(name = "aircraft_code", length = 3)
    private String code;

    @Column(name = "model", nullable = false)
    private String model;

    @Column(name = "range", nullable = false)
    private Integer range;
}
