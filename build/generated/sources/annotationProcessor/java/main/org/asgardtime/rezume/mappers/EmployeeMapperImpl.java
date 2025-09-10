package org.asgardtime.rezume.mappers;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.asgardtime.rezume.dto.EmployeeDto;
import org.asgardtime.rezume.model.Employee;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-10T17:21:46+0300",
    comments = "version: 1.6.3, compiler: IncrementalProcessingEnvironment from gradle-language-java-9.0.0.jar, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class EmployeeMapperImpl implements EmployeeMapper {

    @Override
    public EmployeeDto toDto(Employee employee) {
        if ( employee == null ) {
            return null;
        }

        EmployeeDto.EmployeeDtoBuilder employeeDto = EmployeeDto.builder();

        employeeDto.firstName( employee.getFirstName() );
        employeeDto.lastName( employee.getLastName() );
        employeeDto.email( employee.getEmail() );
        employeeDto.image( employee.getImage() );

        return employeeDto.build();
    }

    @Override
    public List<EmployeeDto> toDto(List<Employee> employees) {
        if ( employees == null ) {
            return null;
        }

        List<EmployeeDto> list = new ArrayList<EmployeeDto>( employees.size() );
        for ( Employee employee : employees ) {
            list.add( toDto( employee ) );
        }

        return list;
    }

    @Override
    public List<Employee> toEntity(List<EmployeeDto> employee) {
        if ( employee == null ) {
            return null;
        }

        List<Employee> list = new ArrayList<Employee>( employee.size() );
        for ( EmployeeDto employeeDto : employee ) {
            list.add( toEntity( employeeDto ) );
        }

        return list;
    }

    @Override
    public Employee toEntity(EmployeeDto employee) {
        if ( employee == null ) {
            return null;
        }

        Employee.EmployeeBuilder employee1 = Employee.builder();

        employee1.firstName( employee.getFirstName() );
        employee1.lastName( employee.getLastName() );
        employee1.email( employee.getEmail() );
        employee1.image( employee.getImage() );

        return employee1.build();
    }
}
