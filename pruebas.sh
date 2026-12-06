#!/bin/bash
CMD="${CMD:-java -cp target/classes Main}"
FILTRO='^(===== FARMACIA|Seleccione una opci|[0-9]+\. +(Registrar lote|Consultar existencias|Consultar stock|Retirar lotes|Reporte FEFO|Inventario alfab|Lotes con mayor|Armar despacho|Consultar despacho a salir|Confirmar despacho|Anular despacho|Reporte de despachos|Salir))'

p() { echo "" >&2; echo "################ PASO $1 ################" >&2; sleep 0.8; }
e() { printf '%s\n' "$@"; sleep 0.4; }

echo "=== CORRIDA 1: pasos 1 a 19 ===" >&2
{
sleep 1.5
p 1
e 1 L01 "Acetaminofén 500 mg" 200 2027-03-31
e 1 L02 "Amoxicilina 500 mg" 80 2026-12-15
e 1 L03 "Acetaminofén 500 mg" 50 2026-12-31
e 1 L04 "Ibuprofeno 400 mg" 15 2027-06-30
e 1 L05 "Losartán 50 mg" 120 2026-11-30
e 1 L03 "Acetaminofén 500 mg" 50 2026-12-31
e 7
p 2;  e 2 1
p 3;  e 3 20
p 4;  e 5
p 5;  e 6
p 6;  e 7
p 7;  e 8 2 1 70 2026-11-01
e 7
p 8;  e 8 4 2 30 2026-11-01
p 9;  e 8 1 1 300 2026-11-01
e 7
p 10; e 8 3 4 20 2026-11-01
p 11; e 8 4 4 10 2026-12-01
p 12; e 9
p 13; e 10
e 9
p 14; e 11
e 9
e 7
p 15; e 10
e 9
p 16; e 12
p 17; e 4 2026-12-20
e 7
p 18; e 2 1
p 19; e 9 10 11
e 0
} | $CMD | grep --line-buffered -v -E "$FILTRO"

sleep 1
echo "" >&2
echo "=== CORRIDA 2: paso 20 (todo vacío) ===" >&2
{
sleep 1.5
p 20; e 12
e 0
} | $CMD | grep --line-buffered -v -E "$FILTRO"
