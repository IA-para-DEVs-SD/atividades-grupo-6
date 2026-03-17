lista = [1, 2, 4, 3, 5, 2]

def tem_duplicado(lista):
    """Verifica duplicados com early exit — para ao encontrar o primeiro."""
    vistos = set()
    for item in lista:
        if item in vistos:
            return True
        vistos.add(item)
    return False

print(tem_duplicado(lista))


