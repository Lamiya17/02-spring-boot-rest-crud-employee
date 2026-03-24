package com.luv2code.cruddemo.dao;

import com.luv2code.cruddemo.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class EmployeeDAOImpl implements EmployeeDAO {
    private EntityManager entityManager;
    @Autowired
    public EmployeeDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

        @Override
        public List<Employee> findAll() {
            TypedQuery<Employee> theQuery =
                    entityManager.createQuery("from Employee", Employee.class);
            List<Employee> employees = theQuery.getResultList();
            return employees;
        }
public Employee findById(int id) {
        Employee employee = entityManager.find(Employee.class, id);
        return employee;
}
public Employee save(Employee employee) {
        Employee dbEmployee = entityManager.merge(employee);
        return dbEmployee;
}
public void deleteById(int id) {
        Employee employee = entityManager.find(Employee.class, id);
        entityManager.remove(employee);
}

}
