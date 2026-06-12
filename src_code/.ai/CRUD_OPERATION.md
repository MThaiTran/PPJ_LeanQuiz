# Spring Boot Entity Resource Blueprint

### 0. Inputs for Changes

Before generating the resource, you must follow those pre-defined parameters:

- **Entity Name (`<Entity>`):** e.g., `Subject` (Title case)
- **Entity Lowercase (`<entity>`):** e.g., `subject` (Lower case, used for packages and URLs)
- **Base Path (`<base_path>`):** e.g., `com.leanquiz.modules.lms` (The generator will append `.<entity>` to this path. If package/ files already existed then take that existing one and config content if the file is blank/ only contains class name)
- **Entity Specs:** Define the columns here. If nothing defined, leave it blank. Else if the entity is already defined in the code file then take it.
  - _Format:_
    - `fieldName | null allowed ? | type | default_value` (if default value not defined then it wont has default value)
  - _Example:_ `name | NotNull | String | = "ABC"`
- **Request DTOs (`Create<Entity>Request`, `Update<Entity>Request`):** Leave the bodies of these classes completely BLANK. The user will define them manually.

---

# Spring Boot Entity Resource Blueprint

## 1. Directory Structure

```text
[<entity>] << This one should be entity name's lower case. Eg: User -> user
├── [dtos]
│   ├── Create<Entity>Request.java
│   ├── Update<Entity>Request.java
│   ├── <Entity>Response.java
│   └── <Entity>SummaryResponse.java
├── [impl]
│   └── <Entity>ServiceImpl.java
├── <Entity>.java
├── <Entity>Controller.java
├── <Entity>Mapper.java
├── <Entity>Repository.java
└── <Entity>Service.java

```

---

## 2. File Templates

### 2.1 Entity Model

**File:** `<Entity>.java`

```java
package com.leanquiz.modules.<module>.<entity>;

import com.leanquiz.common.base.entity.AuditableEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Table(name = "<entity>")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class <Entity> {

    // TODO: Define specific columns here
    // Example:
    // @Column(name = "name", nullable = false)
    // private String name;
}

```

### 2.2 Data Transfer Objects (DTOs)

**File:** `[dtos]/Create<Entity>Request.java`

```java
package com.leanquiz.modules.<module>.<entity>.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Create<Entity>Request {
    // TODO: Define fields required for creation, add Validation Annotations (@NotBlank, @NotNull)
}

```

**File:** `[dtos]/Update<Entity>Request.java`

```java
package com.leanquiz.modules.<module>.<entity>.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Update<Entity>Request {
    // TODO: Define fields allowed to be updated
}

```

**File:** `[dtos]/<Entity>SummaryResponse.java`
_(Used for list views to prevent heavy payloads)_

```java
package com.leanquiz.modules.<module>.<entity>.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class <Entity>SummaryResponse {
    private UUID id;
    // TODO: Define lightweight fields (e.g., name, short description)
}

```

**File:** `[dtos]/<Entity>Response.java`
_(Used for detailed single-item views)_

```java
package com.leanquiz.modules.<module>.<entity>.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class <Entity>Response {
    private UUID id;
    // TODO: Define all fields, including nested DTOs if relationships exist
}

```

### 2.3 Repository

**File:** `<Entity>Repository.java`

```java
package com.leanquiz.modules.<module>.<entity>;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface <Entity>Repository extends JpaRepository<<Entity>, UUID> {
    // TODO: Add custom query methods if needed
}

```

### 2.4 MapStruct Mapper

**File:** `<Entity>Mapper.java`

```java
package com.leanquiz.modules.<module>.<entity>;

import com.leanquiz.modules.<module>.<entity>.dtos.Create<Entity>Request;
import com.leanquiz.modules.<module>.<entity>.dtos.Update<Entity>Request;
import com.leanquiz.modules.<module>.<entity>.dtos.<Entity>Response;
import com.leanquiz.modules.<module>.<entity>.dtos.<Entity>SummaryResponse;
import org.mapstruct.*;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface <Entity>Mapper {

    <Entity> toEntity(Create<Entity> request);

    <Entity>Response toResponseDto(<Entity> entity);

    <Entity>SummaryResponse toSummaryResponseDto(<Entity> entity);

    void updateEntityFromDto(Update<Entity>Request request, @MappingTarget <Entity> entity);
}

```

### 2.5 Service Interface

**File:** `<Entity>Service.java`

```java
package com.leanquiz.modules.<module>.<entity>;

import com.leanquiz.modules.<module>.<entity>.dtos.Create<Entity>Request;
import com.leanquiz.modules.<module>.<entity>.dtos.Update<Entity>Request;
import com.leanquiz.modules.<module>.<entity>.dtos.<Entity>Response;
import com.leanquiz.modules.<module>.<entity>.dtos.<Entity>SummaryResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface <Entity>Service {

    <Entity>SummaryResponse create(Create<Entity>Request request);

    Page<<Entity>SummaryResponse> getAll(Pageable pageable);

    <Entity>Response getOne(UUID id);

    <Entity>SummaryResponse update(UUID id, Update<Entity>Request request);

    void delete(UUID id);
}

```

### 2.6 Service Implementation

**File:** `[impl]/<Entity>ServiceImpl.java`

```java
package com.leanquiz.modules.<module>.<entity>.impl;

import com.leanquiz.modules.<module>.<entity>.<Entity>;
import com.leanquiz.modules.<module>.<entity>.<Entity>Mapper;
import com.leanquiz.modules.<module>.<entity>.<Entity>Repository;
import com.leanquiz.modules.<module>.<entity>.<Entity>Service;
import com.leanquiz.modules.<module>.<entity>.dtos.Create<Entity>Request;
import com.leanquiz.modules.<module>.<entity>.dtos.Update<Entity>Request;
import com.leanquiz.modules.<module>.<entity>.dtos.<Entity>Response;
import com.leanquiz.modules.<module>.<entity>.dtos.<Entity>SummaryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class <Entity>ServiceImpl implements <Entity>Service {

    private final <Entity>Repository repository;
    private final <Entity>Mapper mapper;

    @Override
    @Transactional
    public <Entity>SummaryResponse create(Create<Entity>Request request) {
        <Entity> entity = mapper.toEntity(request);
        <Entity> savedEntity = repository.save(entity);
        return mapper.toSummaryResponseDto(savedEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<<Entity>SummaryResponse> getAll(Pageable pageable) {
        return repository.findAll(pageable)
                .map(mapper::toSummaryResponseDto);
    }

    @Override
    @Transactional(readOnly = true)
    public <Entity>Response getOne(UUID id) {
        <Entity> entity = repository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.<ENTITY_NOT_FOUND>));
        return mapper.toResponseDto(entity);
    }

    @Override
    @Transactional
    public <Entity>SummaryResponse update(UUID id, Update<Entity>Request request) {
        <Entity> entity = repository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.<ENTITY_NOT_FOUND>));

        mapper.updateEntityFromDto(request, entity);
        <Entity> updatedEntity = repository.save(entity);

        return mapper.toSummaryResponseDto(updatedEntity);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new AppException(ErrorCode.<ENTITY_NOT_FOUND>));
        }
        repository.deleteById(id);
    }
}

```

### 2.7 REST Controller

**File:** `<Entity>Controller.java`

```java
package com.leanquiz.modules.<module>.<entity>;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.modules.<module>.<entity>.dtos.Create<Entity>Request;
import com.leanquiz.modules.<module>.<entity>.dtos.Update<Entity>Request;
import com.leanquiz.modules.<module>.<entity>.dtos.<Entity>Response;
import com.leanquiz.modules.<module>.<entity>.dtos.<Entity>SummaryResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(path = "/<entity>s") // Pluralize entity name, adjust prefix if needed (e.g., /api/v1/<entity>s)
@RequiredArgsConstructor
public class <Entity>Controller {

    private final <Entity>Service service;

    @GetMapping()
    public ResponseEntity<ApiResponse<?>> getAll(@ParameterObject Pageable pageable) {
        ApiResponse<Page<<Entity>SummaryResponse>> response = new ApiResponse<>();
        response.setData(service.getAll(pageable));

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getOne(@PathVariable("id") UUID id) {
        ApiResponse<<Entity>Response> response = new ApiResponse<>();
        response.setData(service.getOne(id));

        return ResponseEntity.ok(response);
    }

    @PostMapping()
    public ResponseEntity<ApiResponse<?>> createOne(@RequestBody @Valid Create<Entity>Request request) {
        ApiResponse<<Entity>SummaryResponse> response = new ApiResponse<>();
        response.setData(service.create(request));

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> updateOne(
            @PathVariable("id") UUID id, @RequestBody @Valid Update<Entity>Request request) {
        ApiResponse<<Entity>SummaryResponse> response = new ApiResponse<>();
        response.setData(service.update(id, request));

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> deleteOne(@PathVariable("id") UUID id) {
        ApiResponse<Void> response = new ApiResponse<>();
        service.delete(id);

        return ResponseEntity.ok(response);
    }
}

```
