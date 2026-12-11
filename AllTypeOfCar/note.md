# Hello World

this is a **bold** and *italic* text example.

## Features
- Live preview
- Supports **bold**
* italic*, and `code`
- Links: [link]
  (https://www.github.com)

### Code Block
```
function hello() {
    console.log('Hello!');
}
```
> this is a blockquote.

| Name | Age |
|------|-----|
| John | 30  |
| Jane | 25  |


# Markdown Quick Reference

Syntax	Output
# Heading 1	Heading 1
## Heading 2	Heading 2
**bold**	bold
*italic*	italic
[link](url)	link
![alt](imgs/img2.jpg)	Image
`code`	code

```Multiple-Code``` multi-code

```
public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter number to create array: ");
        int element = scanner.nextInt();
        int[] arrayElement = new int[element];

        for (int i = 0; i < arrayElement.length;i++){
            System.out.print("Index " + i + " value : " );
            int arrayValue = scanner.nextInt();
            arrayElement[i] = arrayValue;
        }
        int counter = 0;
        System.out.println("-".repeat(30));
        System.out.println("Original Array: " + Arrays.toString(arrayElement));
        System.out.print("enter number to remove: ");
        int indexToRemove = scanner.nextInt();

        int[] tempArray = arrayElement;
        for (int i = 0; i < tempArray.length; i++){
            if (tempArray[i] == indexToRemove){
                counter++;
            };
        }
        int[] newArray = new int[element - counter];
        for (int i = 0, j = 0; i < arrayElement.length; i++){
            if (arrayElement[i] == indexToRemove){
                continue;
            }
            newArray[j]= arrayElement[i];
            j++;
        }
        System.out.println("-".repeat(30));
        System.out.println("remaining array : " + Arrays.toString(newArray));
        System.out.print("removed count: ");
        System.out.println(counter > 0 ? counter : "not found!");
    }
```
- item	Unordered list
1. item	Ordered list
> quote	Blockquote
---	Horizontal rule