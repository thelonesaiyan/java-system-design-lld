# Memory
- The Memory in java is basically divided into two categories

| Stack | HEAP | Meta-space |
| :--- | :--- | :--- |
| It stores the local variables, method frames and params | It stores the objects and their fields | It holds the class info |
| It is per thread | It is shared across threads | It is shared by all objects |
| It is freed when function execution completes | It is freed by the GC |

`Note : Java is always pass by value, i.e. we copy the content and use the copy in the methods,
So any change done in method is not reflected to the caller. But there is a catch in case of Objects,
the referece copy i.e. the address so any change done on the copy of that reference is reflected everywhere 
because the changes are done on the same address.`

## Garbage collector
- If an object becomes unreachable i.e. no field, method or another object are accessing that object, GC will mark that 
as unreachable and can be collected as garbage.
- Anything the GC can't reach is garbage.
- It starts form the roots, i.e. it starts from the first caller stack, like local variables, static fields and follows references.

## Heap Memory
- The heap memory is divided into two generations old and young.
- Old (holds the objects that survived several GC rounds) (GC runs less frequent as time goes by)
- Young (holds the newly created objects) (GC is frequent and quick)

## Static
- The members which are defined as static belongs to the class and not to the object of that class, hence these are stored in the
metadata and are shared among all other objects of the same class.
- It is exactly one copy.
- Static are usually used for constants or the fields which will be required as same for all objects.
