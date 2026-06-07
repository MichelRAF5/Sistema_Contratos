package Entities.Worker;

import Entities.BancoDeHoras.HourContract;
import Entities.Departament.Departmento;
import Entities.Enum.WorkerLevel;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class Worker {

    private String name;
    private WorkerLevel level;
    private Double baseSalary;

    // COMPOSIÇÃO DE OBJETOS
    private Departmento department;
    private List<HourContract> contracts = new ArrayList<>();

    // Construtor padrão
    public Worker() {
    }

    // Construtor com parâmetros
    public Worker(String name, WorkerLevel level, Double baseSalary, Departmento department) {
        this.name = name;
        this.level = level;
        this.baseSalary = baseSalary;
        this.department = department;
    }

    // Getters e Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public WorkerLevel getLevel() {
        return level;
    }

    public void setLevel(WorkerLevel level) {
        this.level = level;
    }

    public Double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(Double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public Departmento getDepartment() {
        return department;
    }

    public void setDepartment(Departmento department) {
        this.department = department;
    }

    public List<HourContract> getContracts() {
        return contracts;
    }

    // Métodos para gerenciar a lista de contratos
    public void addContract(HourContract contract) {
        contracts.add(contract);
    }

    public void removeContract(HourContract contract) {
        contracts.remove(contract);
    }

    // Método para calcular a renda do trabalhador
    public double income(int year, int month) {
        double sum = baseSalary;
        Calendar cal = Calendar.getInstance(); // Corrigido de getinstance() para getInstance()

        for (HourContract c : contracts) {
            cal.setTime(c.getDate());
            int c_year = cal.get(Calendar.YEAR);
            int c_month = 1 + cal.get(Calendar.MONTH);

            if (year == c_year && month == c_month) {
                sum += c.totalValue();
            }
        }
        return sum;
    }
}