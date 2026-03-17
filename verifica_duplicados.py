lista = [1,2,4,3,5]
def tem_duplicado(lista) :
    return len(lista) != len(set(lista))

print(tem_duplicado(lista))


