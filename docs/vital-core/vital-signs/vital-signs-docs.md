# Vital Signs API

The vital signs API stores assessments for an existing patient using Spring Data JPA and the configured H2 in-memory database.

## Domain Model

`VitalSigns` contains:

- Associated `patientId`
- Systolic and diastolic blood pressure in mmHg
- Heart rate in beats per minute
- Respiratory rate in breaths per minute
- Temperature in degrees Celsius
- Oxygen saturation in percent
- Reported symptoms
- Collection timestamp

`VitalSignsRepository` is the domain persistence port. `JpaVitalSignsRepository` maps it to Spring Data JPA persistence. `VitalSignsEntity` is mapped to `vital_signs`, and symptoms are stored in `vital_signs_symptoms`.

## Endpoints

### Create an assessment

`POST /api/vital-signs`

```json
{
  "patientId": "3fa85f64-5717-4562-b3fc-2c963f66afa6",
  "systolicBloodPressure": 120,
  "diastolicBloodPressure": 80,
  "heartRate": 72,
  "respiratoryRate": 16,
  "temperature": 36.5,
  "oxygenSaturation": 98,
  "symptoms": ["headache", "fatigue"],
  "collectedAt": "2026-12-21T18:11:29Z"
}
```

The API returns `201 Created` and a `Location` header. Creating an assessment for an unknown patient returns `400 Bad Request`.

### Find an assessment

`GET /api/vital-signs/{id}`

Returns `200 OK` or `404 Not Found`.

### Find assessments for a patient

`GET /api/vital-signs?patientId={patientId}`

This endpoint returns an array of assessments.

## Architecture

`VitalSignsController` maps HTTP data to and from `VitalSignsRequest` and `VitalSignsResponse`. `VitalSignsService` validates that the associated patient exists and orchestrates persistence. The domain and application layers remain independent of Spring and HTTP.

With the default configuration, vital-sign and patient data is stored in H2 memory. Restarting or stopping the application/database can clear assessments and patients.

`vital-core` is an educational preventive-monitoring simulation, not a clinical diagnosis system.
