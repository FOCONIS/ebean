package org.tests.model.lazywithid;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Tune {

  @Id
  @Column(name = "id")
  Long _id;

  String name;

  @OneToMany(cascade = CascadeType.ALL)
  private List<Looney> loonies = new ArrayList<>();

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public List<Looney> getLoonies() {
    return loonies;
  }

  public void setLoonies(final List<Looney> loonies) {
    this.loonies = loonies;
  }
}
