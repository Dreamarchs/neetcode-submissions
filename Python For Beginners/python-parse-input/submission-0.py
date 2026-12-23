from typing import List

def read_integers() -> List[int]:
    user_list = input()
    int_list = []
    for number in user_list.split(","):
        int_list.append(int(number))

    return int_list

# do not modify the code below
print(read_integers())
print(read_integers())
print(read_integers())
