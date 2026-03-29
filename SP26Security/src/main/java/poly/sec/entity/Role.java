package poly.sec.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data

@Entity
@Table(name="j6roles")
public class Role {
    @Id
    String id;
    String name;
    @OneToMany(mappedBy = "role")
    List<UserRole> userRoles;
}
