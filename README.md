# msedj-catalogos

Catálogos del portal jurídico EDJ: las 26 tablas `edjc_` del esquema `edjbdds`. Las tablas transaccionales (`edjt_`) no se exponen.

Java 21, Spring Boot 4.1.3, PostgreSQL. Puerto 8081, contexto `/msedj-catalogos`.

## Ejecutar

```bash
mvn spring-boot:run
# Swagger: http://localhost:8081/msedj-catalogos/swagger-ui
```

`DB_CONTRASENA` y `EDJ_JWT_SECRETO` son obligatorias y no están en el repositorio. Definirlas como variables de entorno o en `config/application.yml`, en la raíz del proyecto (git ignora esa carpeta):

```yaml
DB_CONTRASENA: <contraseña de la base>
EDJ_JWT_SECRETO: <el mismo secreto en Base64 que usa msedj-login>
```

Opcionales: `DB_URL`, `DB_USUARIO`, `JWT_EMISOR`, `EDJ_CORS_ORIGENES`, `PORT`, `CONTEXT_PATH`, `SWAGGER`, `DOCS`.

## Seguridad

Se usa el `tokenAcceso` de `msedj-login` en `Authorization: Bearer`. `EDJ_JWT_SECRETO` y `JWT_EMISOR` deben ser iguales en ambos servicios.

| Operación | Roles |
|---|---|
| Consultar | OPERATIVO, SUPERVISOR, CENTRAL, ADMIN |
| Crear, editar, dar de baja, reactivar | ADMIN |

El token se verifica localmente (firma, emisor, vigencia, tipo). No se consulta la sesión, así que un token de una sesión cerrada sigue siendo válido aquí hasta que vence (30 min).

## Endpoints

Base: `/api/v1/catalogos/<catalogo>`

| Método | Ruta | Uso |
|---|---|---|
| GET | `` | Lista paginada |
| GET | `/{id}` | Un registro |
| POST | `` | Alta (201) |
| PUT | `/{id}` | Edición |
| DELETE | `/{id}` | Baja lógica (`?motivo=` obligatorio en `modelos-procesales`) |
| PATCH | `/{id}/reactivar` | Reactivación |

Parámetros de la lista: `pagina` (desde 0), `tamano` (50; máximo 200), `activo` (`true` por omisión, `false`, `todos`), `buscar` y los filtros de cada catálogo.

### Con alta, edición y baja

| Catálogo | Tabla | Filtros |
|---|---|---|
| `materias` | edjc_materia | |
| `participaciones-imss` | edjc_participacion_imss | |
| `origenes-documento` | edjc_origen_documento | |
| `estados-agenda` | edjc_estado_agenda | |
| `modalidades-agenda` | edjc_modalidad_agenda | |
| `prioridades-agenda` | edjc_prioridad_agenda | |
| `servicios-institucionales` | edjc_servicio_institucional | |
| `ooad` | edjc_ooad | |
| `roles` | edjc_rol | |
| `permisos` | edjc_permiso | |
| `roles-permisos` | edjc_rol_permiso | `id_rol`, `id_permiso` |
| `genericos` | edjc_catalogo | `cve_catalogo` |
| `genericos-campos` | edjc_catalogo_campo | `id_catalogo` |
| `genericos-items` | edjc_catalogo_item | `id_catalogo`, `cve_catalogo` |
| `calendarios` | edjc_calendario | |
| `dias-inhabiles` | edjc_dia_inhabil | `id_calendario` |
| `modelos-procesales` | edjc_modelo_procesal | `id_materia`, `id_participacion_imss` |

### Solo lectura

El contenido de una versión publicada es inmutable (RN-1) y el borrador lo administra el modelador, que no es parte de este servicio.

| Catálogo | Tabla | Filtros |
|---|---|---|
| `modelos-versiones` | edjc_modelo_version | `id_modelo_procesal`, `tip_estado` |
| `modelos-borradores` | edjc_modelo_borrador | `id_modelo_procesal`, `tip_estado` |
| `etapas` | edjc_etapa | `id_modelo_version`, `id_modelo_procesal`, `id_rol_responsable` |
| `etapas-servicios` | edjc_etapa_servicio | `id_etapa` |
| `documentos-requeridos` | edjc_documento_requerido | `id_etapa` |
| `variables` | edjc_variable | `id_etapa`, `id_modelo_version`, `tip_variable` |
| `reglas-variable` | edjc_regla_variable | `id_variable`, `id_modelo_version` |
| `config-plazos` | edjc_config_plazo | `id_variable`, `id_modelo_version` |
| `rutas` | edjc_ruta | `id_etapa_origen`, `id_modelo_version` |

## Contrato

- Toda respuesta usa el sobre `{businessMessage, data, success, code}`; `code` es igual al estado HTTP. Las listas traen en `data`: `{data, pageNumber, pageSize, totalElements, totalPages, last}`.
- Los campos de cada registro usan el nombre de la columna (`cve_materia`, `des_materia`).
- Al editar se envían todos los campos y, si la tabla lo tiene, `num_version_registro`. Si otro usuario guardó antes, responde 409.
- Las claves (`cve_*`) y los identificadores del registro padre no cambian después del alta.
- No hay borrado físico.

Ejemplo:

```bash
curl -X POST http://localhost:8081/msedj-catalogos/api/v1/catalogos/materias \
  -H "Authorization: Bearer $TOKEN" -H "Content-Type: application/json" \
  -d '{"cve_materia":"MERCANTIL","des_materia":"Mercantil","num_orden":9}'
```

## Pruebas

```bash
mvn test                                                   # capa web y reglas, sin base de datos
EDJ_PRUEBAS_ESCRITURA=true mvn test -Dtest=EscrituraBdIT   # contra la base; revierte la transacción
```
