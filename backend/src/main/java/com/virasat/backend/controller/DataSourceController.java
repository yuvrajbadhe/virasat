
package com.virasat.backend.controller;

import com.virasat.backend.entity.DataSource;
import com.virasat.backend.service.DataSourceService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/data-sources")
public class DataSourceController {

    private final DataSourceService dataSourceService;

    public DataSourceController(
            DataSourceService dataSourceService) {

        this.dataSourceService = dataSourceService;
    }

    // GET: Retrieve approved and active data sources
    @GetMapping("/approved")
    public ResponseEntity<List<DataSource>> getApprovedDataSources() {

        List<DataSource> sources =
                dataSourceService.getApprovedDataSources();

        return ResponseEntity.ok(sources);
    }
}

